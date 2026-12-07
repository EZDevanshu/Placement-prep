class Solution:
    def groupAnagrams(self, strs: list[str]) -> list[list[str]]:
        mp = {}

        for s in range(len(strs)) :
            freq = [0] * 26
            for ch in strs[s] :
                freq[ord(ch) - ord('a')] += 1
            
            mp[s] = freq
          
        new_di = {}

        for k , v in mp.items() :
            freq = tuple(v)

            if freq not in new_di :
                new_di[freq] = []
            
            new_di[freq].append(strs[k])
        
        return list(new_di.values())
