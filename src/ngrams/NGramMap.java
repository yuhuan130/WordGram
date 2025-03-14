package ngrams;

import edu.princeton.cs.algs4.In;

import java.util.Collection;
import java.util.HashMap;

import static ngrams.TimeSeries.MAX_YEAR;
import static ngrams.TimeSeries.MIN_YEAR;

/**
 * An object that provides utility methods for making queries on the
 * Google NGrams dataset (or a subset thereof).
 *
 * An NGramMap stores pertinent data from a "words file" and a "counts
 * file". It is not a map in the strict sense, but it does provide additional
 * functionality.
 *
 * @author Josh Hug
 */
public class NGramMap {
    TimeSeries ts;
    TimeSeries currentWordWeightSeries;
    TimeSeries currentWordCountSeries;
    HashMap<String, TimeSeries> storeCount;
    HashMap<String, TimeSeries> storeWeight;
    String[] splitLine;
    String preWord;



    /**
     * Constructs an NGramMap from WORDSFILENAME and COUNTSFILENAME.
     */
    public NGramMap(String wordsFilename, String countsFilename) {
        In everyWords = new In(wordsFilename);
        In everyCount = new In(countsFilename);
        ts = new TimeSeries();
        currentWordCountSeries = new TimeSeries();
        currentWordWeightSeries = new TimeSeries();
        storeCount = new HashMap<>();
        storeWeight = new HashMap<>();
        preWord = "";

        while (everyCount.hasNextLine()) {
            splitLine = everyCount.readLine().split(",");
            int year = Integer.parseInt(splitLine[0]);
            double data = Double.parseDouble(splitLine[1]);
            ts.put(year, data);
        }

        while (everyWords.hasNextLine()) {
            splitLine = everyWords.readLine().split("\t");
            if (!splitLine[0].equals(preWord)) {
                storeCount.put(splitLine[0], new TimeSeries());
                storeWeight.put(splitLine[0], new TimeSeries());
            }
            preWord = splitLine[0];
            int year = Integer.parseInt(splitLine[1]);
            double data = Double.parseDouble(splitLine[2]);
            currentWordCountSeries = storeCount.get(splitLine[0]);
            currentWordCountSeries.put(year, data);
            if (ts.containsKey(year)) {
                double totalData = ts.get(year);
                currentWordWeightSeries = storeWeight.get(splitLine[0]);
                currentWordWeightSeries.put(year, data / totalData);
            }
        }
    }

    /**
     * Provides the history of WORD between STARTYEAR and ENDYEAR, inclusive of both ends. The
     * returned TimeSeries should be a copy, not a link to this NGramMap's TimeSeries. In other
     * words, changes made to the object returned by this function should not also affect the
     * NGramMap. This is also known as a "defensive copy". If the word is not in the data files,
     * returns an empty TimeSeries.
     */
    public TimeSeries countHistory(String word, int startYear, int endYear) {
        if (!storeCount.containsKey(word)) {
            return new TimeSeries();
        }
        return new TimeSeries(storeCount.get(word), startYear, endYear);
    }

    /**
     * Provides the history of WORD. The returned TimeSeries should be a copy, not a link to this
     * NGramMap's TimeSeries. In other words, changes made to the object returned by this function
     * should not also affect the NGramMap. This is also known as a "defensive copy". If the word
     * is not in the data files, returns an empty TimeSeries.
     */
    public TimeSeries countHistory(String word) {
        if (!storeCount.containsKey(word)) {
            return new TimeSeries();
        }
        return new TimeSeries(storeCount.get(word), MIN_YEAR, MAX_YEAR);
    }

    /**
     * Returns a defensive copy of the total number of words recorded per year in all volumes.
     */
    public TimeSeries totalCountHistory() {
        return new TimeSeries(ts, MIN_YEAR, MAX_YEAR);
    }

    /**
     * Provides a TimeSeries containing the relative frequency per year of WORD between STARTYEAR
     * and ENDYEAR, inclusive of both ends. If the word is not in the data files, returns an empty
     * TimeSeries.
     */
    public TimeSeries weightHistory(String word, int startYear, int endYear) {
        if (!storeCount.containsKey(word)) {
            return new TimeSeries();
        }
        return new TimeSeries(storeWeight.get(word), startYear, endYear);
    }

    /**
     * Provides a TimeSeries containing the relative frequency per year of WORD compared to all
     * words recorded in that year. If the word is not in the data files, returns an empty
     * TimeSeries.
     */
    public TimeSeries weightHistory(String word) {
        if (!storeCount.containsKey(word)) {
            return new TimeSeries();
        }
        return new TimeSeries(storeWeight.get(word), MIN_YEAR, MAX_YEAR);
    }

    /**
     * Provides the summed relative frequency per year of all words in WORDS between STARTYEAR and
     * ENDYEAR, inclusive of both ends. If a word does not exist in this time frame, ignore it
     * rather than throwing an exception.
     */
    public TimeSeries summedWeightHistory(Collection<String> words,
                                          int startYear, int endYear) {
        return new TimeSeries(summedWeightHistory(words), startYear, endYear);
    }

    /**
     * Returns the summed relative frequency per year of all words in WORDS. If a word does not
     * exist in this time frame, ignore it rather than throwing an exception.
     */
    public TimeSeries summedWeightHistory(Collection<String> words) {
        TimeSeries sum = new TimeSeries();
        for (String word : words) {
            if (storeWeight.containsKey(word)) {
                sum = sum.plus(storeWeight.get(word));
            }
        }
        return sum;
    }

}

