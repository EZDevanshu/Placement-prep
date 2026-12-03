class Solution:
    def findDuplicate(self, nums: list[int]) -> int:
        m = Counter(nums)

        for i , j in m.items():
            if j > 1 :
                return i
            
        return 0
