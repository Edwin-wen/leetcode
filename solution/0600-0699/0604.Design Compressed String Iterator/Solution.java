// clang-format off
// ============================================================================
// 604. 迭代压缩字符串 - 方法一：解析存储
//
// 【题目描述】
// 设计并实现一个迭代压缩字符串的数据结构。给定的压缩字符串的形式是，每个字母后面紧跟一个正整数，表示该字母在原始未压缩字符串中出现的次数。
//
// 设计一个数据结构，它支持如下两种操作： next 和 hasNext。
//
// - next() - 如果原始字符串中仍有未压缩字符，则返回下一个字符，否则返回空格。
//
// - hasNext() - 如果原始字符串中存在未压缩的的字母，则返回true，否则返回false。
//
// 示例 1：
//
// 输入：
// ["StringIterator", "next", "next", "next", "next", "next", "next", "hasNext", "next", "hasNext"]
// [["L1e2t1C1o1d1e1"], [], [], [], [], [], [], [], [], []]
// 输出：
// [null, "L", "e", "e", "t", "C", "o", true, "d", true]
//
// 解释：
// StringIterator stringIterator = new StringIterator("L1e2t1C1o1d1e1");
// stringIterator.next(); // 返回 "L"
// stringIterator.next(); // 返回 "e"
// stringIterator.next(); // 返回 "e"
// stringIterator.next(); // 返回 "t"
// stringIterator.next(); // 返回 "C"
// stringIterator.next(); // 返回 "o"
// stringIterator.hasNext(); // 返回 True
// stringIterator.next(); // 返回 "d"
// stringIterator.hasNext(); // 返回 True
//
// 提示：
//
// - 1 <= compressedString.length <= 1000
//
// - compressedString 由小写字母、大写字母和数字组成。
//
// - 在 compressedString 中，单个字符的重复次数在 [1,10 ^9] 范围内。
//
// - next 和 hasNext 的操作数最多为 100 。
//
// 【算法思路】
// 在初始化阶段扫描 compressedString，将每个字母与其后紧跟的多位十进制重复次数解析为 (字符, 次数) 二元组存入数组 d，并维护游标 p 指向当前未耗尽的二元组。
// 调用 next() 时检查 hasNext()，取出 d[p] 的字符并将剩余次数减 1；若次数归零则将游标 p 右移一位。
//
// 【图示推演】
// 输入: 「L1e2t1」, 解析为 d = [('L',1), ('e',2), ('t',1)], p = 0
//   next() -> 取 d[0]='L', 次数 1->0, p 移至 1, 返回 'L'
//   next() -> 取 d[1]='e', 次数 2->1, p 仍为 1, 返回 'e'
//   next() -> 取 d[1]='e', 次数 1->0, p 移至 2, 返回 'e'
//   hasNext() -> p=2 < 3 且 d[2].cnt=1 > 0 => true
//
// 【复杂度分析】
// 时间复杂度：初始化 O(n)，next() 与 hasNext() 均为 O(1)；空间复杂度 O(n)，其中 n 为压缩字符串长度。
// ============================================================================
// clang-format on

class StringIterator {
    private List<Node> d = new ArrayList<>();
    private int p;

    public StringIterator(String compressedString) {
        int n = compressedString.length();
        int i = 0;
        // 顺序扫描压缩字符串，拆分每个字符及其出现次数
        while (i < n) {
            char c = compressedString.charAt(i);
            int x = 0;
            // 循环拼接多位数字字符，得到完整的重复次数
            while (++i < n && Character.isDigit(compressedString.charAt(i))) {
                x = x * 10 + (compressedString.charAt(i) - '0');
            }
            d.add(new Node(c, x));
        }
    }

    public char next() {
        // 若无下一个字符，返回空格字符
        if (!hasNext()) {
            return ' ';
        }
        char ans = d.get(p).c;
        // 扣减当前节点计数，耗尽时移动指针 p
        if (--d.get(p).x == 0) {
            ++p;
        }
        return ans;
    }

    public boolean hasNext() {
        // 检查指针是否仍在列表范围内且当前计数大于 0
        return p < d.size() && d.get(p).x > 0;
    }
}

class Node {
    char c;
    int x;

    Node(char c, int x) {
        this.c = c;
        this.x = x;
    }
}

/**
 * Your StringIterator object will be instantiated and called as such:
 * StringIterator obj = new StringIterator(compressedString);
 * char param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */