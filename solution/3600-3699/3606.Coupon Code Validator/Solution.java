// clang-format off
// ============================================================================
// 3606. 优惠券校验器 - 方法一：模拟
//
// 【题目描述】
// 给你三个长度为 n 的数组，分别描述 n 个优惠券的属性：code、businessLine 和 isActive。其中，第 i 个优惠券具有以下属性：
//
// - code[i]：一个 字符串，表示优惠券的标识符。
//
// - businessLine[i]：一个 字符串，表示优惠券所属的业务类别。
//
// - isActive[i]：一个 布尔值，表示优惠券是否当前有效。
//
// 当以下所有条件都满足时，优惠券被认为是 有效的 ：
//
// - code[i] 不能为空，并且仅由字母数字字符（a-z、A-Z、0-9）和下划线（_）组成。
//
// - businessLine[i] 必须是以下四个类别之一："electronics"、"grocery"、"pharmacy"、"restaurant"。
//
// - isActive[i] 为 true 。
//
// 返回所有 有效优惠券的标识符 组成的数组，按照以下规则排序：
//
// - 先按照其 businessLine 的顺序排序："electronics"、"grocery"、"pharmacy"、"restaurant"。
//
// - 在每个类别内，再按照 标识符的字典序（升序）排序。
//
// 示例 1：
//
// 输入： code = ["SAVE20","","PHARMA5","SAVE@20"], businessLine = ["restaurant","grocery","pharmacy","restaurant"], isActive = [true,true,true,true]
//
// 输出： ["PHARMA5","SAVE20"]
//
// 解释：
//
// - 第一个优惠券有效。
//
// - 第二个优惠券的标识符为空（无效）。
//
// - 第三个优惠券有效。
//
// - 第四个优惠券的标识符包含特殊字符 @（无效）。
//
// 示例 2：
//
// 输入： code = ["GROCERY15","ELECTRONICS_50","DISCOUNT10"], businessLine = ["grocery","electronics","invalid"], isActive = [false,true,true]
//
// 输出： ["ELECTRONICS_50"]
//
// 解释：
//
// - 第一个优惠券无效，因为它未激活。
//
// - 第二个优惠券有效。
//
// - 第三个优惠券无效，因为其业务类别无效。
//
// 提示：
//
// - n == code.length == businessLine.length == isActive.length
//
// - 1 <= n <= 100
//
// - 0 <= code[i].length, businessLine[i].length <= 100
//
// - code[i] 和 businessLine[i] 由可打印的 ASCII 字符组成。
//
// - isActive[i] 的值为 true 或 false。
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
