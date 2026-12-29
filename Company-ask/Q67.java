class Solution {
    public int myAtoi(String s) {
        int i = 0;
        String str = "";
        // remove leading white space form str
        while(i < s.length() && s.charAt(i) == ' ') {
            i++;
        }
        str = s.substring(i);

        int sign = 0;
        String str2 = "";
        i = 0;
        // care of sign of num
        if(i < str.length() && (str.charAt(i) == '-' || str.charAt(i) == '+')) {
            if (str.charAt(i) == '-') {
                sign = 1;
            }
            i++;
        }
        // remove leading zero
        while(i < str.length() && str.charAt(i) == '0') {
            i++;
        }
        str2 = str.substring(i);

        String str3 = "";
        i = 0;
        while(i < str2.length()) {
            if (!Character.isDigit(str2.charAt(i))) {
                break;
            }
            else {
                str3 += str2.charAt(i);
                i++;
            }
        }

        long res = 0;

        for(int j = 0 ; j < str3.length() ; j++) {
            int dgt = str3.charAt(j) - '0';
            res =  dgt + res * 10;

            if(sign == 0 && res > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if(sign == 1 && -res < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
        }

        return sign == 1 ? (int) - res : (int) res;
    }
}