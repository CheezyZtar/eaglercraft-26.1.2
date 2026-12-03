package net.minecraft.client.renderer;

/** Horizontal square-radius visibility test for chunk-section meshes. */
public final class SectionRenderDistance {

        private SectionRenderDistance() {
        }

        public static boolean contains(int sectionX, int sectionZ, int centerX, int centerZ,
                        int renderDistance) {
                if (renderDistance < 0) {
                        return false;
                }
                return Math.abs((long) sectionX - centerX) <= renderDistance
                                && Math.abs((long) sectionZ - centerZ) <= renderDistance;
        }
}
