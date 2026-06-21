package com.apptasticsoftware.rssreader.module.spotify.internal;

import com.apptasticsoftware.rssreader.module.spotify.SpotifyItemData;

import java.util.Objects;

public class SpotifyItemDataImpl implements SpotifyItemData, SpotifyItemDataProvider {
    private boolean explicit;

    @Override
    public SpotifyItemData spotifyItemData() {
        return this;
    }

    @Override
    public boolean isExplicit() {
        return explicit;
    }

    @Override
    public void setExplicit(boolean explicit) {
        this.explicit = explicit;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SpotifyItemDataImpl that = (SpotifyItemDataImpl) o;
        return isExplicit() == that.isExplicit();
    }

    @Override
    public int hashCode() {
        return Objects.hash(isExplicit());
    }
}
