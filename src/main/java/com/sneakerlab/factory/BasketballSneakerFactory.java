
package com.sneakerlab.factory;

import com.sneakerlab.model.BasketballSneaker;
import com.sneakerlab.model.CourtSurface;
import com.sneakerlab.model.AnkleSupport;
import com.sneakerlab.model.TractionLevel;
import com.sneakerlab.model.Sneaker;

public class BasketballSneakerFactory extends SneakerFactory {

    // Creates and returns a basketball sneaker.
    @Override
    public Sneaker createSneaker() {

        return new BasketballSneaker(
                "Nike",
                "LeBron 21",
                "EU 40",
                "Red",
                180.0,
                CourtSurface.INDOOR,
                AnkleSupport.HIGH,
                TractionLevel.HIGH
        );
    }
}
