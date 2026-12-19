class Solution:
    def shuffle(self, nums: List[int], n: int) -> List[int]:
        li = []

        l = 0 
        r = n 

        while r < 2 * n :
            li.append(nums[l])
            li.append(nums[r])
            l+=1
            r += 1

        return li

