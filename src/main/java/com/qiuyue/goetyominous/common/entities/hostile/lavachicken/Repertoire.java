package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

public final class Repertoire {
    public static final int MAX_HP = 300;
    public static final int[] DURATION = new int[]{0, 320, 300, 300, 360, 400, 400, 800};
    public static final int[] GUARD_TICK = new int[]{-1, 0, 259, 0, 0, 0, 0, -1};
    public static final int[][][] STAGES = new int[][][]{new int[0][], new int[][]{{2, 3, 9, 6}, {15, 4, 17}, {10, 11, 12}, {1, 18, 19}}, new int[][]{{21, 24, 23, 39, 38}, {28, 22, 26, 37}, {29, 30, 25, 40, 35}, {20, 27, 31, 32, 33, 36}}, new int[][]{{41, 44, 46, 53, 54}, {43, 48, 50, 57, 58}, {47, 49, 51, 59, 61}, {42, 45, 52, 55, 56, 60}}, new int[][]{{63, 64, 68, 72, 73}, {65, 66, 70, 76, 82}, {62, 69, 71, 77, 78}, {67, 74, 75, 79, 80, 81}}, new int[][]{{83, 84, 94, 95, 97}, {85, 87, 88, 99, 100, 103}, {89, 90, 91, 101, 102}, {86, 92, 93, 96, 98, 104}}, new int[][]{{106, 110, 114, 116, 122}, {105, 108, 111, 118, 123}, {109, 112, 113, 117, 124}, {107, 115, 119, 120, 121}}, new int[][]{{6, 3, 4, 39, 106, 14, 114, 110, 116, 23, 63, 72, 41, 48, 53, 54, 44, 43, 24, 83, 84, 17, 94, 97, 9, 2, 21, 38, 12, 95}, {15, 108, 66, 85, 64, 73, 28, 29, 30, 22, 51, 61, 25, 26, 46, 70, 82, 76, 31, 37, 32, 33, 65, 10, 50, 57, 58, 49, 60}, {36, 100, 104, 103, 56, 35, 62, 71, 69, 77, 78, 68, 52, 55, 59, 42, 45, 47, 87, 88, 99, 93, 20, 27, 89, 90, 91, 101, 102, 13}, {119, 67, 75, 74, 80, 81, 105, 111, 112, 122, 123, 124, 86, 92, 96, 98, 79, 40, 113, 115, 117, 118, 109, 120, 11, 18, 107, 121}}};
    public static final int[][] GROUPS = new int[][]{new int[0], {6, 3, 4, 39, 106, 14}, {114, 110, 116, 23, 63, 72}, {41, 48, 53, 54, 44, 43}, {24, 83, 84, 17, 94, 97}, {9, 2, 21, 38, 12, 95}, {15, 108, 66, 85, 64, 73}, {28, 29, 30, 22, 51, 61}, {25, 26, 46, 70, 82, 76}, {31, 37, 32, 33, 65}, {10, 50, 57, 58, 49, 60}, {36, 100, 104, 103, 56, 35}, {62, 71, 69, 77, 78, 68}, {52, 55, 59, 42, 45, 47}, {87, 88, 99, 93, 20, 27}, {89, 90, 91, 101, 102, 13}, {119, 67, 75, 74, 80, 81}, {105, 111, 112, 122, 123, 124}, {86, 92, 96, 98, 79, 40}, {113, 115, 117, 118, 109, 120}, {11, 18, 107, 121}};
    private static final boolean[] FINAL_SET = new boolean[125];
    static final int FOCUS_COUNT;

    private Repertoire() {
    }

    public static int tier(float hp) {
        return hp <= 75.0f ? 3 : (hp <= 150.0f ? 2 : (hp <= 225.0f ? 1 : 0));
    }

    public static boolean unlocked(int life, int tier, int id) {
        if (life == 7) {
            return id > 0 && id < FINAL_SET.length && FINAL_SET[id];
        }
        for (int i = 0; i <= tier; ++i) {
            for (int focus : STAGES[life][i]) {
                if (focus != id) continue;
                return true;
            }
        }
        return false;
    }

    static {
        int count = 0;
        int[][] nArray = STAGES[7];
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            int[] section;
            for (int id : section = nArray[i]) {
                if (FINAL_SET[id]) {
                    throw new IllegalStateException("Duplicate final focus " + id);
                }
                Repertoire.FINAL_SET[id] = true;
                ++count;
            }
        }
        FOCUS_COUNT = count;
    }
}

