package io.github.arkosammy12.jsweep.game;

public enum PresetDifficulty implements MineSweeperGameDifficulty {
    BEGINNER(9, 9, 10, "Beginner"),
    INTERMEDIATE(16, 16, 40, "Intermediate"),
    EXPERT(30, 16, 99, "Expert");

    private final int gridWidth;
    private final int gridHeight;
    private final int mineCount;
    private final String name;

    PresetDifficulty(int gridWidth, int gridHeight, int mineCount, String name) {
        this.gridWidth = gridWidth;
        this.gridHeight = gridHeight;
        this.mineCount = mineCount;
        this.name = name;
    }

    @Override
    public int getGridWidth() {
        return this.gridWidth;
    }

    @Override
    public int getGridHeight() {
        return this.gridHeight;
    }

    @Override
    public int getMineCount() {
        return this.mineCount;
    }

    public String getName() {
        return this.name;
    }

}