package be.swsb.coderetreat.javarover.obstacledetection;

import be.swsb.coderetreat.javarover.JPosition;
import org.jspecify.annotations.Nullable;

public interface JScanner {
    @Nullable JObstacle scan(JPosition position);
}
