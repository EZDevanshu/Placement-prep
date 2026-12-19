class Solution:
    def repeatedSubstringPattern(self, s: str) -> bool:
        new = s + s 
        # first and last remove karva thi apde 2 copies distroy kari chi pachi 'check' string ma jo s hoy to true else false
        check = new[1:-1]

        return s in check 