package io.github.arkosammy12.jsweep.ui;

import io.github.arkosammy12.jsweep.game.MineSweeperGameDifficulty;

record MineSweeperCustomDifficulty(int gridWidth, int gridHeight, int mineCount) implements MineSweeperGameDifficulty {

    public MineSweeperCustomDifficulty {

        if (gridHeight < 1) {
            throw new IllegalArgumentException("La cantidad de filas de la cuadricula no puede ser negativa!");
        }

        if (gridWidth < 8) {
            throw new IllegalArgumentException("La cantidad de columnas de la cuadricula no puede ser menor que 8!");
        }

        if (mineCount < 1) {
            throw new IllegalArgumentException("La cantidad de minas no puede ser menor que 1!");
        }

        int totalCells = gridHeight * gridWidth;
        if (totalCells - 1 - mineCount < 0) {
            throw new IllegalArgumentException("La cantidad de minas '%d' no puede ser mayor que la cantidad total de celdas menos uno!".formatted(mineCount));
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
