package org.animetracker.services.extrators;

import org.animetracker.model.ExtractData;

public interface ExtractorInterface {
    public ExtractData extract(String path);
}
