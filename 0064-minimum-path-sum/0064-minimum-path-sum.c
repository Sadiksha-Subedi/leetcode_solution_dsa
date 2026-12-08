
int minPathSum(int** grid, int gridSize, int* gridColSize) {
    // First row: can only come from the left
    for (int j = 1; j < gridColSize[0]; j++) {
        grid[0][j] += grid[0][j - 1];
    }

    // First column: can only come from above
    for (int i = 1; i < gridSize; i++) {
        grid[i][0] += grid[i - 1][0];
    }

    // Remaining cells
    for (int i = 1; i < gridSize; i++) {
        for (int j = 1; j < gridColSize[i]; j++) {
            grid[i][j] += fmin(grid[i - 1][j], grid[i][j - 1]);
        }
    }

    return grid[gridSize - 1][gridColSize[gridSize - 1] - 1];
}
