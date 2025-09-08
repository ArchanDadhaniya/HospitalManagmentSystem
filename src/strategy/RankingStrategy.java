package strategy;

import util.CandidateSlot;
import java.util.List;

public interface RankingStrategy {
    List<CandidateSlot> rank(List<CandidateSlot> candidateSlots);
}
