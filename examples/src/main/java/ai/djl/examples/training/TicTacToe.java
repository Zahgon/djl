/*
 * Copyright 2020 Amazon.com, Inc. or its affiliates. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"). You may not use this file except in compliance
 * with the License. A copy of the License is located at
 *
 * http://aws.amazon.com/apache2.0/
 *
 * or in the "license" file accompanying this file. This file is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES
 * OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language governing permissions
 * and limitations under the License.
 */
package ai.djl.examples.training;

import ai.djl.modality.rl.ActionSpace;
import ai.djl.modality.rl.LruReplayBuffer;
import ai.djl.modality.rl.ReplayBuffer;
import ai.djl.modality.rl.env.RlEnv;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import java.util.Arrays;

/**
 * A simple {@link RlEnv} for playing TicTacToe.
 */
public class TicTacToe implements RlEnv {

    private NDManager manager;

    private State state;

    private ReplayBuffer replayBuffer;

    /**
     * Constructs a {@link TicTacToe} with a basic {@link LruReplayBuffer}.
     *
     * @param manager the manager for creating the game in
     * @param batchSize the number of steps to train on per batch
     * @param replayBufferSize the number of steps to hold in the buffer
     */
    public TicTacToe(NDManager manager, int batchSize, int replayBufferSize) {
        this(manager, new LruReplayBuffer(batchSize, replayBufferSize));
    }

    /**
     * Constructs a {@link TicTacToe}.
     *
     * @param manager the manager for creating the game in
     * @param replayBuffer the replay buffer for storing data
     */
    public TicTacToe(NDManager manager, ReplayBuffer replayBuffer) {
        this.manager = manager;
        this.state = new State(new int[9], 1);
        this.replayBuffer = replayBuffer;
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList getObservation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ActionSpace getActionSpace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Step step(NDList action, boolean training) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Step[] getBatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The {@link ai.djl.modality.rl.env.RlEnv.Step} for {@link TicTacToe}.
     */
    static final class TicTacToeStep implements RlEnv.Step {

        private NDManager manager;

        private State preState;

        private State postState;

        private NDList action;

        private TicTacToeStep(NDManager manager, State preState, State postState, NDList action) {
            this.manager = manager;
            this.preState = preState;
            this.postState = postState;
            this.action = action;
        }

        @Override
        public NDList getPreObservation() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NDList getAction() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NDList getPostObservation() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ActionSpace getPostActionSpace() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NDArray getReward() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isDone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A helper to manage the state of the game at a moment in time.
     */
    private static final class State {

        int[] board;

        int turn;

        private State(int[] board, int turn) {
            this.board = board;
            this.turn = turn;
        }

        private NDList getObservation(NDManager manager) {
            return new NDList(manager.create(board), manager.create(turn));
        }

        private ActionSpace getActionSpace(NDManager manager) {
            ActionSpace actionSpace = new ActionSpace();
            for (int i = 0; i < 9; i++) {
                if (board[i] == 0) {
                    actionSpace.add(new NDList(manager.create(i)));
                }
            }
            return actionSpace;
        }

        private boolean isDraw() {
            for (int i = 0; i < 9; i++) {
                if (board[i] == 0) {
                    return false;
                }
            }
            return true;
        }

        private int getWinner() {
            // win vertically
            for (int i = 0; i < 3; i++) {
                if (board[i] != 0 && board[i] == board[i + 3] && board[i] == board[i + 6]) {
                    return board[i];
                }
            }
            // win horizontally
            for (int i = 0; i < 9; i += 3) {
                if (board[i] != 0 && board[i] == board[i + 1] && board[i] == board[i + 2]) {
                    return board[i];
                }
            }
            // win descending diagonal
            if (board[0] != 0 && board[0] == board[4] && board[0] == board[8]) {
                return board[0];
            }
            // win ascending diagonal
            if (board[2] != 0 && board[2] == board[4] && board[2] == board[6]) {
                return board[2];
            }
            // no winner
            return 0;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
