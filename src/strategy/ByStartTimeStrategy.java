package strategy;

import util.CandidateSlot;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ByStartTimeStrategy implements RankingStrategy {
    @Override
    public List<CandidateSlot> rank(List<CandidateSlot> candidateSlots) {
        return candidateSlots.stream()
                .sorted(Comparator.comparingInt((CandidateSlot cs) -> cs.getSlot().getStartHour())
                        .thenComparing((cs1, cs2) -> Double.compare(cs2.getDoctor().getRating(), cs1.getDoctor().getRating())))
                .collect(Collectors.toList());
    }
}
