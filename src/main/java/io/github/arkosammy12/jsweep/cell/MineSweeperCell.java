package io.github.arkosammy12.jsweep.cell;

import io.github.arkosammy12.jsweep.game.MineSweeperBoard;

public abstract sealed class MineSweeperCell permits MineCell, NumberCell {

    protected final MineSweeperBoard board;
    protected final int x;
    protected final int y;
    private boolean isFlagged;

    public MineSweeperCell(MineSweeperBoard board, int x, int y) {
        if (x < 0) {
            throw new IllegalArgumentException("The x coordinate '%d' of the cell cannot be negative!".formatted(x));
        }
        if (y < 0) {
            throw new IllegalArgumentException("The y coordinate '%d' of the cell cannot be negative!".formatted(y));
        }
        this.board = board;
        this.x = x;
        this.y = y;
    }

    public final void toggleFlagged() {
        this.isFlagged = !this.isFlagged;
    }

    public boolean isFlagged() {
        return this.isFlagged;
    }

    public abstract void reveal();

}