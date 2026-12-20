package cn.test006.t_io.test005;

import java.io.IOException;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.builder.DefaultMp4Builder;
import com.googlecode.mp4parser.authoring.container.mp4.MovieCreator;
import com.googlecode.mp4parser.authoring.tracks.AppendTrack;
import com.googlecode.mp4parser.authoring.tracks.CroppedTrack;

import cn.utils.CloseStreamUtil;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Test006 {
    /**
     * 
     * 合并视频
     * @param videolist: 所有视频地址集合
     * @param mergevideofile: 目标文件
     * @return
     * 
     */
    public static String mergevideo(List<String> videolist, File mergevideofile) {
        FileOutputStream fos = null;
        FileChannel fc = null;
        try {
            List<Movie> sourcemovies = new ArrayList<>();
            for (String video : videolist) {
                sourcemovies.add(MovieCreator.build(video));
            }
            List<Track> videotracks = new LinkedList<>();
            List<Track> audiotracks = new LinkedList<>();
            for (Movie movie : sourcemovies) {
                for (Track track : movie.getTracks()) {
                    if ("soun".equals(track.getHandler())) {
                        audiotracks.add(track);
                    }

                    if ("vide".equals(track.getHandler())) {
                        videotracks.add(track);
                    }
                }
            }

            Movie mergemovie = new Movie();
            if (audiotracks.size() > 0) {
                mergemovie.addTrack(new AppendTrack(audiotracks.toArray(new Track[audiotracks.size()])));
            }
            if (videotracks.size() > 0) {
                mergemovie.addTrack(new AppendTrack(videotracks.toArray(new Track[videotracks.size()])));
            }

            Container out = new DefaultMp4Builder().build(mergemovie);
            fos = new FileOutputStream(mergevideofile);
            fc = fos.getChannel();
            out.writeContainer(fc);
            return mergevideofile.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            CloseStreamUtil.closeOutputStream(fos);
            CloseStreamUtil.autoClose(fc);
        }
        return null;
    }

    public static void main(String[] args) throws IOException {
        String path1 = "E:/chromeDown/cut/北京飞厦门.mp4";
        String path2 = "E:/chromeDown/cut/";
        double[] times = {0,320,320,600};
        cutvideo(path1, path2, times);
    }
    
    
    /**
     * 
     * 剪切视频
     * @param srcvideopath
     * @param dstvideopath
     * @param times
     * @throws ioexception
     * 
     */
    public static void cutvideo(String srcvideopath, String dstvideopath, double[] times) throws IOException {
        int dstvideonumber = times.length / 2;
        String[] dstvideopathes = new String[dstvideonumber];
        for (int i = 0; i < dstvideonumber; i++) {
            dstvideopathes[i] = dstvideopath + "cutoutput-" + i + ".mp4";
        }
        int timescount = 0;
        for (int idst = 0; idst < dstvideopathes.length; idst++) {
            // movie movie = new moviecreator().build(new
            // randomaccessfile("/home/sannies/suckerpunch-distantplanet_h1080p/suckerpunch-distantplanet_h1080p.mov",
            // "r").getchannel());
            Movie movie = MovieCreator.build(srcvideopath);
            List<Track> tracks = movie.getTracks();
            movie.setTracks(new LinkedList<Track>());
            // remove all tracks we will create new tracks from the old
            double starttime1 = times[timescount];
            double endtime1 = times[timescount + 1];
            timescount = timescount + 2;
            boolean timecorrected = false;
            // here we try to find a track that has sync samples. since we can only start
            // decoding
            // at such a sample we should make sure that the start of the new fragment is
            // exactly
            // such a frame
            for (Track track : tracks) {
                if (track.getSyncSamples() != null && track.getSyncSamples().length > 0) {
                    if (timecorrected) {
                        // this exception here could be a false positive in case we have multiple tracks
                        // with sync samples at exactly the same positions. e.g. a single movie
                        // containing
                        // multiple qualities of the same video (microsoft smooth streaming file)
                        throw new RuntimeException(
                                "the starttime has already been corrected by another track with syncsample. not supported.");
                    }

                    starttime1 = correcttimetosyncsample(track, starttime1, false);
                    endtime1 = correcttimetosyncsample(track, endtime1, true);
                    timecorrected = true;
                }
            }

            for (Track track : tracks) {
                long currentsample = 0;
                double currenttime = 0;
                double lasttime = -1;
                long startsample1 = -1;
                long endsample1 = -1;
                for (int i = 0; i < track.getSampleDurations().length; i++) {
                    long delta = track.getSampleDurations()[i];
                    if (currenttime > lasttime && currenttime <= starttime1) {
                        // current sample is still before the new starttime
                        startsample1 = currentsample;
                    }

                    if (currenttime > lasttime && currenttime <= endtime1) {
                        // current sample is after the new start time and still before the new endtime
                        endsample1 = currentsample;
                    }
                    lasttime = currenttime;
                    currenttime += (double) delta / (double) track.getTrackMetaData().getTimescale();
                    currentsample++;
                }
                // movie.addtrack(new appendtrack(new clippedtrack(track, startsample1,
                // endsample1), new clippedtrack(track, startsample2, endsample2)));
                movie.addTrack(new CroppedTrack(track, startsample1, endsample1));
            }

            long start1 = System.currentTimeMillis();
            Container out = new DefaultMp4Builder().build(movie);
            long start2 = System.currentTimeMillis();
            FileOutputStream fos = new FileOutputStream(String.format(dstvideopathes[idst]));
            FileChannel fc = fos.getChannel();
            out.writeContainer(fc);
            long start3 = System.currentTimeMillis();
            CloseStreamUtil.closeOutputStream(fos);
            CloseStreamUtil.autoClose(fc);
        }
    }

    private static double correcttimetosyncsample(Track track, double cuthere, boolean next) {
        double[] timeofsyncsamples = new double[track.getSyncSamples().length];
        long currentsample = 0;
        double currenttime = 0;
        for (int i = 0; i < track.getSampleDurations().length; i++) {
            long delta = track.getSampleDurations()[i];
            if (Arrays.binarySearch(track.getSyncSamples(), currentsample + 1) >= 0) {
                // samples always start with 1 but we start with zero therefore +1
                timeofsyncsamples[Arrays.binarySearch(track.getSyncSamples(), currentsample + 1)] = currenttime;
            }
            currenttime += (double) delta / (double) track.getTrackMetaData().getTimescale();
            currentsample++;
        }

        double previous = 0;
        for (double timeofsyncsample : timeofsyncsamples) {
            if (timeofsyncsample > cuthere) {
                if (next) {
                    return timeofsyncsample;
                } else {
                    return previous;
                }
            }
            previous = timeofsyncsample;
        }
        return timeofsyncsamples[timeofsyncsamples.length - 1];
    }
}
