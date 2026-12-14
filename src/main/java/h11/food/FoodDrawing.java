package h11.food;

import fopbot.DrawingContext;
import fopbot.PaintUtils;
import fopbot.SvgBasedDrawing;
import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.awt.*;
import java.util.Objects;

@DoNotTouch
public class FoodDrawing extends SvgBasedDrawing<Food> {

    /**
     * Defines the different types of food images used for rendering.
     */
    private enum FoodRenderType {
        NORMAL_FRUIT("/images/normal_fruit.svg"),
        DETACH_FRUIT("/images/detach_fruit.svg"),
        SHRINK_FRUIT("/images/shrink_fruit.svg");

        final String path;

        FoodRenderType(String path) {
            this.path = path;
        }
    }

    /**
     * Creates a food drawing with one image slot for each food render type.
     */
    public FoodDrawing() {
        super(FoodRenderType.values().length);
    }


    @Override
    protected Image getCurrentDrawingImage(Food entity) {
        if(entity instanceof NormalFruit) return getImage(0);
        else if(entity instanceof DetachFruit) return getImage(1);
        else if(entity instanceof ShrinkFruit) return getImage(2);
        throw new IllegalArgumentException("Unknown: " + entity.getClass());
    }

    @Override
    protected void loadImages(int targetSize, @NotNull DrawingContext<? extends Food> context) {
        for (FoodRenderType renderType : FoodRenderType.values()) {
            Image image = PaintUtils.loadFieldImage(
                Objects.requireNonNull(
                    getClass().getResourceAsStream(renderType.path),
                    "Resource not found: " + renderType.path
                ),
                0,                     // Direction - UP
                targetSize                        // scale to the actual size of a field
            );
            setImage(renderType.ordinal(), image);
        }
    }
}
