package ngordnet;
import edu.princeton.cs.algs4.In;
import ngrams.NGramMap;

import java.util.ArrayList;
import java.util.HashMap;


public class NGordNetFile {
    protected ArrayList<ArrayList<Integer>> edges;
    protected HashMap<String, ArrayList<Integer>> wordMap;
    protected HashMap<Integer, ArrayList<String>> numberMap;
    public NGramMap ngm;

    public NGordNetFile(String synsetsFile, String hyponymsFile, NGramMap ngm) {
        this.ngm = ngm;
        In hypoFile = new In(hyponymsFile);
        In synFile = new In(synsetsFile);
        String[] splitLine;
        String[] synsets;
        wordMap = new HashMap<>();
        numberMap = new HashMap<>();
        edges = new ArrayList<>();
        int vertex;
        while (synFile.hasNextLine()) {
            splitLine = synFile.readLine().split(",");
            synsets = splitLine[1].split(" ");
            vertex = Integer.parseInt(splitLine[0]);
            for (String word : synsets) {
                if (wordMap.containsKey(word)) {
                    wordMap.get(word).add(vertex);
                } else {
                    wordMap.put(word, new ArrayList<>());
                    wordMap.get(word).add(vertex);
                }
                if (numberMap.containsKey(vertex)) {
                    numberMap.get(vertex).add(word);
                } else {
                    numberMap.put(vertex, new ArrayList<>());
                    numberMap.get(vertex).add(word);
                }
            }
            edges.add(new ArrayList<>());
        }
        while (hypoFile.hasNextLine()) {
            splitLine = hypoFile.readLine().split(",");
            vertex = Integer.parseInt(splitLine[0]);
            for (int i = 1; i < splitLine.length; i++) {
                edges.get(vertex).add(Integer.parseInt(splitLine[i]));
            }
        }
    }

}
