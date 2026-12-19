class Solution {
    public String multiply(String num1, String num2) {
        if (num1.length() < num2.length()) return multiply(num2, num1);

        List<String> inter = new ArrayList<>();

        int max = 0;

        for (int i = 0; i < num2.length(); ++i) {
            inter.add(multiply(num1, (num2.charAt(i) - '0'), num2.length() - 1 - i));
            max = Math.max(max, inter.getLast().length());
        }

        StringBuilder sb = new StringBuilder();

        int carry = 0;
        for (int pos = 0; pos < max; ++pos) {
            int sum = 0;

            for (String ir : inter) {
                sum += ir.length() - 1 >= pos ? (ir.charAt(ir.length() - 1 - pos) - '0') : 0;
            }

            sum += carry;

            int res = sum % 10;
            carry = sum / 10;

            sb.append((char)(res + '0'));
        }

        sb = sb.reverse();

        if (carry > 0) {
            sb.insert(0, carry);
        }

        return trimZero(sb.toString());
    }

    private String trimZero(String a) {
        int start = 0;

        while (start < a.length()) {
            if (a.charAt(start) != '0') break;
            start++;
        }

        if (start == a.length()) return "0";
        return a.substring(start);
    }

    private String multiply(String a, int x, int shift) {
        StringBuilder sb = new StringBuilder();

        int carry = 0;

        for (int i = a.length() - 1; i >= 0; --i) {
            int c = a.charAt(i) - '0';
            int res = (c * x) + carry;
            char digit = (char) ((res % 10) + '0');
            carry = res / 10;
            sb.append(digit);
        }

        sb = sb.reverse();
        while (shift-- > 0) sb.append('0');

        if (carry > 0) {
            sb.insert(0, carry);
        }

        return sb.toString();
    }
}
