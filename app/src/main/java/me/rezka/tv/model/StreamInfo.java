package me.rezka.tv.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StreamInfo {

    /** One quality entry as offered by the site for a title/voiceover. */
    public static final class Quality {
        public final int height;
        public final String label;
        public final String url;
        public final String type; // "hls" or "mp4"

        public Quality(int height, String label, String url, String type) {
            this.height = height;
            this.label = label;
            this.url = url;
            this.type = type;
        }
    }

    public final String url;
    public final String type; // "hls" or "dash"
    public final String poster;
    public final Map<String, String> headers;
    public final List<Quality> qualities;

    public StreamInfo(String url, String type, String poster, Map<String, String> headers) {
        this(url, type, poster, headers, new ArrayList<Quality>());
    }

    public StreamInfo(String url, String type, String poster, Map<String, String> headers,
                      List<Quality> qualities) {
        this.url = url;
        this.type = type;
        this.poster = poster == null ? "" : poster;
        this.headers = headers == null ? new HashMap<String, String>() : headers;
        this.qualities = qualities == null ? new ArrayList<Quality>() : qualities;
    }
}
