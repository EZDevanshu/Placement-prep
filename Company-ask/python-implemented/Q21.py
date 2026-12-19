class Solution:
    def nextGreaterElement(self, nums1: list[int], nums2: list[int]) -> list[int]:
        res = [-1] * len(nums1)

        m = {nums1[i] : i for i in range(len(nums1))}

        for i in range(len(nums2)) :
            if nums2[i] in nums1 :
                for j in range(i,len(nums2)) :
                    if nums2[j] > nums2[i] :
                        res[m[nums2[i]]] = nums2[j]
                        break
        
        return res