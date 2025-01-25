from typing import List
from collections import defaultdict

class Solution:
    def lexicographicallySmallestArray(self, nums: List[int], limit: int) -> List[int]:
        n = len(nums)
        num_idx_pairs = sorted([(num, i) for i, num in enumerate(nums)])
        groups = []
        
        start = 0
        for end in range(1, n):
            if num_idx_pairs[end][0] - num_idx_pairs[end - 1][0] > limit:
                groups.append(num_idx_pairs[start:end])
                start = end
        groups.append(num_idx_pairs[start:])
        
        result = [0] * n
        for group in groups:
            indices = sorted([idx for num, idx in group])
            values = [num for num, idx in group]
            
            for i in range(len(indices)):
                result[indices[i]] = values[i]
        
        return result
