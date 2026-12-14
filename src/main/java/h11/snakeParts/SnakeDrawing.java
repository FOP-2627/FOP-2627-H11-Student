package h11.snakeParts;

import fopbot.*;
import fopbot.Robot;
import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Objects;

/**
 * Renders snake entities (head/body/tail) using preloaded SVG images.
 * Selects the correct image index of head based on direction.
 * Selects the correct image index of body and tail based on shape and rotation.
 */
@DoNotTouch
public class SnakeDrawing extends SvgBasedDrawing<Robot> {
    private static final int DIRECTIONS = 4;
    private static final int NORMAL_OFFSET = 0;
    private static final int SPECIAL_OFFSET = SnakeRenderType.values().length * DIRECTIONS;

    /**
     * Defines the different types of images used to render a snake.
     */
    private enum SnakeRenderType {
        SNAKE_HEAD("/images/snake_head.svg"),
        SNAKE_BODY_CORNER("/images/snake_body_corner.svg"),
        SNAKE_BODY("/images/snake_body.svg"),
        SNAKE_TAIL("/images/snake_tail.svg");
        final String path;

        SnakeRenderType(String path) {
            this.path = path;
        }
    }

    /**
     * Creates a drawing for snake entities.
     * The drawing reserves image slots for all snake render types,
     * directions, and rendering variants.
     */
    public SnakeDrawing() {
        super(SnakeDrawing.SnakeRenderType.values().length * DIRECTIONS * 2);
    }

    @Override
    protected Image getCurrentDrawingImage(Robot entity) {
        Integer index = getImageIndex(entity);

        if (index == null) {
            return null;
        }

        if (entity instanceof BodySegment segment && segment.isDetachAbilityActive()) {
            return getImage(index + SPECIAL_OFFSET);
        }

        return getImage(index + NORMAL_OFFSET);
    }

    /**
     * Determines the image index used to render the specified robot entity.
     * For head segments, the index is based on the entity's direction.
     * For body segments, the index is based on their shape and rotation.
     *
     * @param entity the robot entity to determine the image index for
     * @return the corresponding image index, or {@code null} if the body segment
     *         has no shape or is located on another robot
     * @throws IllegalArgumentException if the entity is neither a head nor a body segment
     */
    private Integer getImageIndex(Robot entity) {
        if (entity instanceof HeadSegment) {
            return entity.getDirection().ordinal();
        }

        if (entity instanceof BodySegment body) {
            Shape shape = body.getShape();

            if (shape == null || body.isOnAnotherRobot()) {
                return null;
            }

            return switch (shape) {
                case TRUNK_CORNER_TOP_LEFT,
                     TRUNK_CORNER_TOP_RIGHT,
                     TRUNK_CORNER_BOTTOM_RIGHT,
                     TRUNK_CORNER_BOTTOM_LEFT ->
                    4 + shape.getRotationIndex();

                case TRUNK_STRAIGHT ->
                    8 + shape.getRotationIndex();

                case TAIL_UP,
                     TAIL_RIGHT,
                     TAIL_DOWN,
                     TAIL_LEFT ->
                    12 + shape.getRotationIndex();
            };
        }

        throw new IllegalArgumentException("Unknown entity type: " + entity.getClass());
    }

    @Override
    protected void loadImages(int targetSize, @NotNull DrawingContext<? extends Robot> context) {
        for (SnakeDrawing.SnakeRenderType renderType : SnakeDrawing.SnakeRenderType.values()) {
            for (int direction = 0; direction < DIRECTIONS; direction++) {
                Image image = PaintUtils.loadFieldImage(
                    Objects.requireNonNull(
                        getClass().getResourceAsStream(renderType.path),
                        "Resource not found: " + renderType.path
                    ),
                    direction * 90,
                    targetSize
                );
                int index = renderType.ordinal() * 4 + direction;
                setImage(index + NORMAL_OFFSET, tintImage(image, new Color(67, 56, 202)));
                setImage(index + SPECIAL_OFFSET, tintImage(image, Color.GRAY));
            }
        }
    }

    /**
     * Applies the special color tint to the specified image.

     * @param source the image to tint
     * @return a new image with the special color applied
     */
    private Image tintImage(Image source, Color color) {
        BufferedImage tinted = new BufferedImage(
            source.getWidth(null),
            source.getHeight(null),
            BufferedImage.TYPE_INT_ARGB
        );

        Graphics2D graphics = tinted.createGraphics();
        graphics.drawImage(source, 0, 0, null);
        graphics.setComposite(AlphaComposite.SrcAtop);
        graphics.setColor(color);
        graphics.fillRect(0, 0, tinted.getWidth(), tinted.getHeight());
        graphics.dispose();

        return tinted;
    }
}
