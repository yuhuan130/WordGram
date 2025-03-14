package main;

import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;
import ngordnet.NGordNetFile;
import ngordnet.NGordNetFind;
import ngrams.NGramMap;

import java.util.TreeSet;


public class HyponymsHandler extends NgordnetQueryHandler {
    NGordNetFind map;
    NGramMap ngm;
    TreeSet<String> commonWord;

    public HyponymsHandler(NGordNetFile map) {
        this.ngm = map.ngm;
        this.map = new NGordNetFind(map, ngm);
    }

    @Override
    public String handle(NgordnetQuery q) {
        commonWord = new TreeSet<>(map.find(q.words().get(0)));
        for (String word : q.words()) {
            commonWord.retainAll(map.find(word));
        }
        commonWord = map.findWithYear(commonWord, q.startYear(), q.endYear(), q.k());
        return String.valueOf(commonWord);
    }
}
