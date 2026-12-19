class Solution:
    def intersection(self, nums1: list[int], nums2: list[int]) -> list[int]:
        
        s1 = list(set(nums1))
        s2 = list(set(nums2))

        s1.sort()
        s2.sort()

        final = []

        for i in s1 :
            if i in s2 :
                final.append(i)
        
        return final