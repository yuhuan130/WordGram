package main;

import browser.NgordnetQueryHandler;
import ngordnet.NGordNetFile;
import ngrams.NGramMap;


public class AutograderBuddy {
    /** Returns a HyponymHandler */
    public static NgordnetQueryHandler getHyponymsHandler(
            String wordFile, String countFile,
            String synsetFile, String hyponymFile) {
        NGramMap ngm = new NGramMap(wordFile, countFile);
        NGordNetFile hnf = new NGordNetFile(synsetFile, hyponymFile, ngm);
        return new HyponymsHandler(hnf);
    }
}
