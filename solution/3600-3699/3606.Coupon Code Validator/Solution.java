// clang-format off
// ============================================================================
// 3606. 优惠券校验器 - 方法一：模拟
//
// 【算法思路】
// 用哈希集合保存四个合法业务类别：electronics、grocery、pharmacy、restaurant（恰好按字典序排列）。
// 遍历所有优惠券，筛选同时满足 isActive[i] 为真、业务类别合法、且 code[i] 非空且仅含字母数字或下划线的下标加入 idx。
// 对有效下标按 (businessLine[i], code[i]) 升序排序，最后依次取出对应的 code[i] 返回。
//
// 【图示推演】
// 以 code = [「SAVE20」,「」,「PHARMA5」,「SAVE@20」] 为例：
// i=0: 激活+restaurant+合法字符 -> 有效
// i=1: code 为空 -> 无效；i=3: 含 '@' -> 无效
// i=2: 激活+pharmacy+合法字符 -> 有效
// 按 (businessLine, code) 排序：pharmacy < restaurant -> [「PHARMA5」, 「SAVE20」]
//
// 【复杂度分析】
// 时间复杂度 O(n log n + L)，空间复杂度 O(n)，其中 n 为优惠券数，L 为字符串总长。
// ============================================================================
// clang-format on

class Solution {
    public List<String> validateCoupons(String[] code, String[] businessLine, boolean[] isActive) {
        List<Integer> idx = new ArrayList<>();
        Set<String> bs
            = new HashSet<>(Arrays.asList("electronics", "grocery", "pharmacy", "restaurant"));

        for (int i = 0; i < code.length; i++) {
            // 同时校验激活状态、合法业务类别及标识符字符合法性
            if (isActive[i] && bs.contains(businessLine[i]) && check(code[i])) {
                idx.add(i);
            }
        }

        // 按业务类别升序、标识符字典序升序对有效下标排序
        idx.sort((i, j) -> {
            int cmp = businessLine[i].compareTo(businessLine[j]);
            if (cmp != 0) {
                return cmp;
            }
            return code[i].compareTo(code[j]);
        });

        List<String> ans = new ArrayList<>();
        for (int i : idx) {
            ans.add(code[i]);
        }
        return ans;
    }

    private boolean check(String s) {
        if (s.isEmpty()) {
            return false;
        }
        for (char c : s.toCharArray()) {
            // 校验标识符仅包含字母、数字或下划线
            if (!Character.isLetterOrDigit(c) && c != '_') {
                return false;
            }
        }
        return true;
    }
}
