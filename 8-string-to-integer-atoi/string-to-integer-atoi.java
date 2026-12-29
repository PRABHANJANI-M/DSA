class Solution {
     public int myAtoi(String s) 
     { int i = 0, n = s.length();
      while (i < n && s.charAt(i) == ' ') { 
        i++; 
        } if 
        (i == n) { return 0; } int sign = 1; char c = s.charAt(i); if (c == '-' || c == '+') {
             sign = (c == '-') ? -1 : 1; i++; } long r = 0;
              while (i < n && Character.isDigit(s.charAt(i))) { 
                r = r * 10 + (s.charAt(i) - '0'); 
                if (sign == 1 && r > Integer.MAX_VALUE) { 
                    return Integer.MAX_VALUE; 
                    } if (sign == -1 && -r < Integer.MIN_VALUE) {
                         return Integer.MIN_VALUE; 
                         } i++; 
                         } return (int) (r * sign);
                          } 
                          }