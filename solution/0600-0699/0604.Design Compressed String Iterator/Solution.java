// clang-format off
// ============================================================================
// 604. 迭代压缩字符串 - 方法一：解析存储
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