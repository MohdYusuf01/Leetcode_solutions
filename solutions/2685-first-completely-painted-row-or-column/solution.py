class Solution(object):
    def firstCompleteIndex(self, arr, mat):
      m, n = len(mat), len(mat[0])
      position_map = {}
      for r in range(m):
          for c in range(n):
              position_map[mat[r][c]] = (r, c)
      row_paints = [0] * m
      col_paints = [0] * n
      for i, num in enumerate(arr):
          r, c = position_map[num]
          row_paints[r] += 1
          col_paints[c] += 1
          if row_paints[r] == n or col_paints[c] == m:
            return i       
