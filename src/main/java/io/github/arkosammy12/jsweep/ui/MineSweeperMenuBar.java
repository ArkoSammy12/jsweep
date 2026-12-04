package io.github.arkosammy12.jsweep.ui;

import io.github.arkosammy12.jsweep.game.MineSweeperGameDifficulty;
import io.github.arkosammy12.jsweep.game.PresetDifficulty;

import javax.swing.*;
import java.awt.GridLayout;;

final class MineSweeperMenuBar extends JMenuBar {

    private static final int STARTING_CUSTOM_GRID_HEIGHT = 20;
    private static final int STARTING_CUSTOM_GRID_WIDTH = 30;
    private static final int STARTING_CUSTOM_GRID_MINES = 145;

    private MineSweeperGameDifficulty currentDifficulty = PresetDifficulty.BEGINNER;
    private MineSweeperCustomDifficulty currentCustomDifficulty = new MineSweeperCustomDifficulty(STARTING_CUSTOM_GRID_WIDTH, STARTING_CUSTOM_GRID_HEIGHT, STARTING_CUSTOM_GRID_MINES);

    MineSweeperMenuBar(MineSweeperFrame mineSweeperFrame) {
        JMenu gameMenu = new JMenu("Game");

        JMenuItem newGameItem = new JMenuItem("New Game");
        newGameItem.addActionListener(_ -> mineSweeperFrame.getMineSweeper().newGame());
        gameMenu.add(newGameItem);

        JMenuItem closeItem = new JMenuItem("Exit");
        closeItem.addActionListener(_ -> mineSweeperFrame.close());
        gameMenu.add(closeItem);

        this.add(gameMenu);

        JMenu difficultyMenu = new JMenu("Difficulty");
        ButtonGroup difficultyButtonGroup = new ButtonGroup();
        for (PresetDifficulty presetDifficulty : PresetDifficulty.values()) {
            JRadioButtonMenuItem difficultyButton = new JRadioButtonMenuItem(presetDifficulty.getName());
            difficultyButton.setSelected(presetDifficulty == this.currentDifficulty);
            difficultyButton.addActionListener(_ -> this.currentDifficulty = presetDifficulty);
            difficultyButtonGroup.add(difficultyButton);
            difficultyMenu.add(difficultyButton);
        }

        JRadioButtonMenuItem customDifficultyButton = new JRadioButtonMenuItem("Custom");
        customDifficultyButton.addActionListener(_ -> this.currentDifficulty = this.currentCustomDifficulty);
        difficultyButtonGroup.add(customDifficultyButton);
        difficultyMenu.add(customDifficultyButton);

        JPanel customDifficultyPanel = new JPanel(new GridLayout(3, 2));

        SpinnerNumberModel heightModel = new SpinnerNumberModel();
        heightModel.setMinimum(1);
        heightModel.setValue(STARTING_CUSTOM_GRID_HEIGHT);
        JSpinner heightSpinner = new JSpinner(heightModel);

        SpinnerNumberModel widthModel = new SpinnerNumberModel();
        widthModel.setMinimum(8);
        widthModel.setValue(STARTING_CUSTOM_GRID_WIDTH);
        JSpinner widthSpinner = new JSpinner(widthModel);

        SpinnerNumberModel minesModel = new SpinnerNumberModel();
        minesModel.setMinimum(0);
        minesModel.setValue(STARTING_CUSTOM_GRID_MINES);
        JSpinner minesSpinner = new JSpinner(minesModel);

        Runnable updateCurrentCustomDifficulty = () -> {
            if (!(heightSpinner.getValue() instanceof Integer height)) {
                return;
            }
            if (!(widthSpinner.getValue() instanceof Integer width)) {
                return;
            }
            if (!(minesSpinner.getValue() instanceof Integer mines)) {
                return;
            }
            
            int maxMines = (width * height) - 1;
            if (mines > maxMines) {
                mines = maxMines;
                minesSpinner.setValue(maxMines);
            }
            this.currentCustomDifficulty = new MineSweeperCustomDifficulty(width, height, mines);
            this.currentDifficulty = this.currentCustomDifficulty;
            customDifficultyButton.setSelected(true);
        };


        heightSpinner.addChangeListener(_ -> updateCurrentCustomDifficulty.run());
        widthSpinner.addChangeListener(_ -> updateCurrentCustomDifficulty.run());
        minesSpinner.addChangeListener(_ -> updateCurrentCustomDifficulty.run());
    
        customDifficultyPanel.add(new JLabel("Height: "));
        customDifficultyPanel.add(heightSpinner);

        customDifficultyPanel.add(new JLabel("Width: "));
        customDifficultyPanel.add(widthSpinner);

        customDifficultyPanel.add(new JLabel("Mines: "));
        customDifficultyPanel.add(minesSpinner);

        difficultyMenu.add(customDifficultyPanel);

        this.add(difficultyMenu);
    }

    MineSweeperGameDifficulty getCurrentDifficulty() {
        return this.currentDifficulty;
    }

}