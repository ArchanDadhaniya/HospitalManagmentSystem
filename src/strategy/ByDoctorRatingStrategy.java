package strategy;

import util.CandidateSlot;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ByDoctorRatingStrategy implements RankingStrategy {
    @Override
    public List<CandidateSlot> rank(List<CandidateSlot> candidateSlots) {
        return candidateSlots.stream()
                .sorted(Comparator.comparingDouble((CandidateSlot cs) -> -cs.getDoctor().getRating())
                        .thenComparingInt(cs -> cs.getSlot().getStartHour()))
                .collect(Collectors.toList());
    }
}
