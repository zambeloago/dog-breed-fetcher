package dogapi;

import java.util.*;

/**
 * This BreedFetcher caches fetch request results to improve performance and
 * lessen the load on the underlying data source. An implementation of BreedFetcher
 * must be provided. The number of calls to the underlying fetcher are recorded.
 *
 * If a call to getSubBreeds produces a BreedNotFoundException, then it is NOT cached
 * in this implementation. The provided tests check for this behaviour.
 *
 * The cache maps the name of a breed to its list of sub breed names.
 */
    public class CachingBreedFetcher implements BreedFetcher {
        private BreedFetcher breedFetcher;
        private final Map<String, List<String>> cache = new HashMap<>();
        private int callsMade = 0;
    public CachingBreedFetcher(BreedFetcher breedFetcher) {
        this.breedFetcher = breedFetcher;
    }

        @Override
        public List<String> getSubBreeds(String breed) throws BreedFetcher.BreedNotFoundException {

            if (cache.get(breed) == null) {
                callsMade ++;
                List<String> subbreeds = breedFetcher.getSubBreeds(breed);
                cache.put(breed, subbreeds);
                return subbreeds;
            }
            else {
                return cache.get(breed);
            }
        }

        public int getCallsMade() {
            return callsMade;
        }
    }