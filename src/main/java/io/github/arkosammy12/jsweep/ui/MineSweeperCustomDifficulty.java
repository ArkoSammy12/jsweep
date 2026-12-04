package io.github.arkosammy12.jsweep.ui;

import io.github.arkosammy12.jsweep.game.MineSweeperGameDifficulty;

record MineSweeperCustomDifficulty(int gridWidth, int gridHeight, int mineCount) implements MineSweeperGameDifficulty {

    public MineSweeperCustomDifficulty {

        if (gridHeight < 1) {
            throw new IllegalArgumentException("The grid height cannot be zero or negative!");
        }

        if (gridWidth < 8) {
            throw new IllegalArgumentException("The grid width cannot be less than 8!");
        }

        if (mineCount < 1) {
            throw new IllegalArgumentException("La mine count cannot be zero or negative!");
        }

        int totalCells = gridHeight * gridWidth;
        if (totalCells - 1 - mineCount < 0) {
            throw new IllegalArgumentException("The mine count '%d' cannot be greater than the total amount of cells minus one!".formatted(mineCount));
        }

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
    
}
