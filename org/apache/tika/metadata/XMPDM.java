package org.apache.tika.metadata;

import java.util.Date;

public interface XMPDM {
    @Deprecated
    public static class ChannelTypePropertyConverter {
        private static final Property property;

        static {
            ChannelTypePropertyConverter.property = XMPDM.AUDIO_CHANNEL_TYPE;
        }

        public static String convert(Object object0) {
            if(object0 instanceof String) {
                return (String)object0;
            }
            if(object0 instanceof Integer) {
                int v = (int)(((Integer)object0));
                if(v == 1) {
                    return "Mono";
                }
                switch(v) {
                    case 2: {
                        return "Stereo";
                    }
                    case 5: {
                        return "5.1";
                    }
                    case 7: {
                        return "7.1";
                    }
                    default: {
                        return null;
                    }
                }
            }
            return null;
        }

        public static void convertAndSet(Metadata metadata0, Object object0) {
            if(object0 instanceof Integer || object0 instanceof Long) {
                metadata0.set(ChannelTypePropertyConverter.property, ChannelTypePropertyConverter.convert(object0));
            }
            if(object0 instanceof Date) {
                metadata0.set(ChannelTypePropertyConverter.property, ((Date)object0));
            }
            if(object0 instanceof String) {
                metadata0.set(ChannelTypePropertyConverter.property, ((String)object0));
            }
        }
    }

    public static final Property ABS_PEAK_AUDIO_FILE_PATH;
    public static final Property ALBUM;
    public static final Property ALBUM_ARTIST;
    public static final Property ALT_TAPE_NAME;
    public static final Property ARTIST;
    public static final Property AUDIO_CHANNEL_TYPE;
    public static final Property AUDIO_COMPRESSOR;
    public static final Property AUDIO_MOD_DATE;
    public static final Property AUDIO_SAMPLE_RATE;
    public static final Property AUDIO_SAMPLE_TYPE;
    public static final Property COMPILATION;
    public static final Property COMPOSER;
    public static final Property COPYRIGHT;
    public static final Property DISC_NUMBER;
    public static final Property DURATION;
    public static final Property ENGINEER;
    public static final Property FILE_DATA_RATE;
    public static final Property GENRE;
    public static final Property INSTRUMENT;
    public static final Property KEY;
    public static final Property LOG_COMMENT;
    public static final Property LOOP;
    public static final Property METADATA_MOD_DATE;
    public static final Property NUMBER_OF_BEATS;
    public static final Property PULL_DOWN;
    public static final Property RELATIVE_PEAK_AUDIO_FILE_PATH;
    public static final Property RELEASE_DATE;
    public static final Property SCALE_TYPE;
    public static final Property SCENE;
    public static final Property SHOT_DATE;
    public static final Property SHOT_LOCATION;
    public static final Property SHOT_NAME;
    public static final Property SPEAKER_PLACEMENT;
    public static final Property STRETCH_MODE;
    public static final Property TAPE_NAME;
    public static final Property TEMPO;
    public static final Property TIME_SIGNATURE;
    public static final Property TRACK_NUMBER;
    public static final Property VIDEO_ALPHA_MODE;
    public static final Property VIDEO_ALPHA_UNITY_IS_TRANSPARENT;
    public static final Property VIDEO_COLOR_SPACE;
    public static final Property VIDEO_COMPRESSOR;
    public static final Property VIDEO_FIELD_ORDER;
    public static final Property VIDEO_FRAME_RATE;
    public static final Property VIDEO_MOD_DATE;
    public static final Property VIDEO_PIXEL_ASPECT_RATIO;
    public static final Property VIDEO_PIXEL_DEPTH;

    static {
        XMPDM.ABS_PEAK_AUDIO_FILE_PATH = Property.internalURI("xmpDM:absPeakAudioFilePath");
        XMPDM.ALBUM = Property.externalText("xmpDM:album");
        XMPDM.ALT_TAPE_NAME = Property.externalText("xmpDM:altTapeName");
        XMPDM.ARTIST = Property.externalText("xmpDM:artist");
        XMPDM.ALBUM_ARTIST = Property.externalText("xmpDM:albumArtist");
        XMPDM.AUDIO_MOD_DATE = Property.internalDate("xmpDM:audioModDate");
        XMPDM.AUDIO_SAMPLE_RATE = Property.internalInteger("xmpDM:audioSampleRate");
        XMPDM.AUDIO_SAMPLE_TYPE = Property.internalClosedChoise("xmpDM:audioSampleType", new String[]{"8Int", "16Int", "32Int", "32Float"});
        XMPDM.AUDIO_CHANNEL_TYPE = Property.internalClosedChoise("xmpDM:audioChannelType", new String[]{"Mono", "Stereo", "5.1", "7.1"});
        XMPDM.AUDIO_COMPRESSOR = Property.internalText("xmpDM:audioCompressor");
        XMPDM.COMPILATION = Property.externalInteger("xmpDM:compilation");
        XMPDM.COMPOSER = Property.externalText("xmpDM:composer");
        XMPDM.COPYRIGHT = Property.externalText("xmpDM:copyright");
        XMPDM.DISC_NUMBER = Property.externalInteger("xmpDM:discNumber");
        XMPDM.DURATION = Property.externalReal("xmpDM:duration");
        XMPDM.ENGINEER = Property.externalText("xmpDM:engineer");
        XMPDM.FILE_DATA_RATE = Property.internalRational("xmpDM:fileDataRate");
        XMPDM.GENRE = Property.externalText("xmpDM:genre");
        XMPDM.INSTRUMENT = Property.externalText("xmpDM:instrument");
        XMPDM.KEY = Property.internalClosedChoise("xmpDM:key", new String[]{"C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B"});
        XMPDM.LOG_COMMENT = Property.externalText("xmpDM:logComment");
        XMPDM.LOOP = Property.internalBoolean("xmpDM:loop");
        XMPDM.NUMBER_OF_BEATS = Property.internalReal("xmpDM:numberOfBeats");
        XMPDM.METADATA_MOD_DATE = Property.internalDate("xmpDM:metadataModDate");
        XMPDM.PULL_DOWN = Property.internalClosedChoise("xmpDM:pullDown", new String[]{"WSSWW", "SSWWW", "SWWWS", "WWWSS", "WWSSW", "WSSWW_24p", "SSWWW_24p", "SWWWS_24p", "WWWSS_24p", "WWSSW_24p"});
        XMPDM.RELATIVE_PEAK_AUDIO_FILE_PATH = Property.internalURI("xmpDM:relativePeakAudioFilePath");
        XMPDM.RELEASE_DATE = Property.externalDate("xmpDM:releaseDate");
        XMPDM.SCALE_TYPE = Property.internalClosedChoise("xmpDM:scaleType", new String[]{"Major", "Minor", "Both", "Neither"});
        XMPDM.SCENE = Property.externalText("xmpDM:scene");
        XMPDM.SHOT_DATE = Property.externalDate("xmpDM:shotDate");
        XMPDM.SHOT_LOCATION = Property.externalText("xmpDM:shotLocation");
        XMPDM.SHOT_NAME = Property.externalText("xmpDM:shotName");
        XMPDM.SPEAKER_PLACEMENT = Property.externalText("xmpDM:speakerPlacement");
        XMPDM.STRETCH_MODE = Property.internalClosedChoise("xmpDM:stretchMode", new String[]{"Fixed length", "Time-Scale", "Resample", "Beat Splice", "Hybrid"});
        XMPDM.TAPE_NAME = Property.externalText("xmpDM:tapeName");
        XMPDM.TEMPO = Property.internalReal("xmpDM:tempo");
        XMPDM.TIME_SIGNATURE = Property.internalClosedChoise("xmpDM:timeSignature", new String[]{"2/4", "3/4", "4/4", "5/4", "7/4", "6/8", "9/8", "12/8", "other"});
        XMPDM.TRACK_NUMBER = Property.externalInteger("xmpDM:trackNumber");
        XMPDM.VIDEO_ALPHA_MODE = Property.externalClosedChoise("xmpDM:videoAlphaMode", new String[]{"straight", "pre-multiplied"});
        XMPDM.VIDEO_ALPHA_UNITY_IS_TRANSPARENT = Property.internalBoolean("xmpDM:videoAlphaUnityIsTransparent");
        XMPDM.VIDEO_COLOR_SPACE = Property.internalClosedChoise("xmpDM:videoColorSpace", new String[]{"sRGB", "CCIR-601", "CCIR-709"});
        XMPDM.VIDEO_COMPRESSOR = Property.internalText("xmpDM:videoCompressor");
        XMPDM.VIDEO_FIELD_ORDER = Property.internalClosedChoise("xmpDM:videoFieldOrder", new String[]{"Upper", "Lower", "Progressive"});
        XMPDM.VIDEO_FRAME_RATE = Property.internalOpenChoise("xmpDM:videoFrameRate", new String[]{"24", "NTSC", "PAL"});
        XMPDM.VIDEO_MOD_DATE = Property.internalDate("xmpDM:videoModDate");
        XMPDM.VIDEO_PIXEL_DEPTH = Property.internalClosedChoise("xmpDM:videoPixelDepth", new String[]{"8Int", "16Int", "32Int", "32Float"});
        XMPDM.VIDEO_PIXEL_ASPECT_RATIO = Property.internalRational("xmpDM:videoPixelAspectRatio");
    }
}

