package com.apptasticsoftware.rssreader.module.spotify;

import com.apptasticsoftware.rssreader.module.spotify.internal.SpotifyItemDataProvider;

public interface SpotifyItemData {

    default boolean isExplicit() {
        return ((SpotifyItemDataProvider) this).spotifyItemData().isExplicit();
    }

    default void setExplicit(boolean explicit) {
        ((SpotifyItemDataProvider) this).spotifyItemData().setExplicit(explicit);
    }
}
