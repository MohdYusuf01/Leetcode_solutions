class Solution:
    def gridGame(self, grid):
        top = sum(grid[0])
        bottom = 0
        result = float('inf')
        
        for i in range(len(grid[0])):
            top -= grid[0][i]
            result = min(result, max(top, bottom))
            bottom += grid[1][i]
        
        return result
