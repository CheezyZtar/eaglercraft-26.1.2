import net.minecraft.client.renderer.SectionRenderDistance;

public class SectionRenderDistanceTest {

        private static int failures;

        private static void check(boolean actual, boolean expected, String description) {
                if (actual != expected) {
                        System.out.println("FAIL: " + description + " (expected " + expected
                                        + ", got " + actual + ")");
                        failures++;
                }
        }

        public static void main(String[] args) {
                check(SectionRenderDistance.contains(0, 0, 0, 0, 2), true, "center section is visible");
                check(SectionRenderDistance.contains(2, -2, 0, 0, 2), true, "inclusive square edge is visible");
                check(SectionRenderDistance.contains(3, 0, 0, 0, 2), false, "section beyond X radius is hidden");
                check(SectionRenderDistance.contains(0, -3, 0, 0, 2), false, "section beyond negative Z radius is hidden");
                check(SectionRenderDistance.contains(-2, 2, 0, 0, 2), true, "negative section coordinates are handled");
                check(SectionRenderDistance.contains(0, 0, 0, 0, -1), false, "negative radius hides all sections");

                if (failures != 0) {
                        System.exit(1);
                }
                System.out.println("SectionRenderDistanceTest: all visibility bounds hold");
        }
}
