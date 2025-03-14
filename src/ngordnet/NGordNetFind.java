package ngordnet;

import ngrams.NGramMap;

import java.util.ArrayList;
import java.util.TreeMap;
import java.util.TreeSet;

public class NGordNetFind {
    ArrayList<Integer> allNumbers;
    NGordNetFile path;
    TreeSet<String> allWords;
    NGramMap ngm;



    public NGordNetFind(NGordNetFile file, NGramMap ngm) {
        path = file;
        this.ngm = ngm;
    }

    public TreeSet<String> find(String word) {
        allNumbers = new ArrayList<>();
        allWords = new TreeSet<>();
        if (!path.wordMap.containsKey(word)) {
            return allWords;
        }
        for (int i : path.wordMap.get(word)) {
            allNumbers.add(i);
            finding(i);
        }
        for (int i : allNumbers) {
            allWords.addAll(path.numberMap.get(i));
        }
        return allWords;
    }

    private void finding(int vertex) {
        for (int i : path.edges.get(vertex)) {
            allNumbers.add(i);
            finding(i);
        }
    }

    public TreeSet<String> findWithYear(TreeSet<String> words, int startYear, int endYear, int k) {
        TreeMap<Double, TreeSet<String>> wordsPair = new TreeMap<>();
        allWords = new TreeSet<>();
        if (words.isEmpty()) {
            return words;
        }
        for (String word : words) {
            Double collect = 0.0;
            for (Double cc : ngm.countHistory(word, startYear, endYear).data()) {
                collect += cc;
            }
            collect = -collect;
            if (collect < 0.0 || k == 0) {
                if (!wordsPair.containsKey(collect)) {
                    wordsPair.put(collect, new TreeSet<>());
                }
                wordsPair.get(collect).add(word);
            }
        }
        if (k == 0) {
            k = -1;
        }
        for (Double iter : wordsPair.keySet()) {
            for (String single : wordsPair.get(iter)) {
                allWords.add(single);
                k -= 1;
                if (k == 0) {
                    return allWords;
                }
            }
        }
        return allWords;
    }
}
