// clang-format off
// ============================================================================
// 1656. 设计有序流 - 方法一：数组模拟
//
// 【算法思路】
// 使用长度为 n + 1 的数组 data 按编号 1~n 存储字符串，指针 ptr 初始指向 1。
// 每次调用 insert(idKey, value) 时，先将 value 存入 data[idKey]；
// 然后只要 ptr 未越界且 data[ptr] 非空，就不断将 data[ptr] 加入结果列表并将 ptr 右移一位。
//
// 【图示推演】
// 示例：n = 5，ptr = 1
//   insert(3, c): data=[_, _, _, c, _, _]，data[1] 空 -> 返回 []，ptr=1
//   insert(1, a): data=[_, a, _, c, _, _]，连续输出 [a] -> ptr=2
//   insert(2, b): data=[_, a, b, c, _, _]，连续输出 [b, c] -> ptr=4
//
// 【复杂度分析】
// 时间复杂度：均摊 O(1)，n 次插入过程中指针 ptr 总共最多右移 n 次，总时间 O(n)。
// 空间复杂度：O(n)，数组 data 存储最多 n 个字符串。
// ============================================================================
// clang-format on

class OrderedStream {
    private int ptr = 1;
    private String[] data;

    public OrderedStream(int n) {
        // 分配长度为 n+1 的数组存储编号 1~n 的数据
        data = new String[n + 1];
    }

    public List<String> insert(int idKey, String value) {
        // 将 value 存入对应下标 idKey
        data[idKey] = value;
        List<String> ans = new ArrayList<>();
        // 从 ptr 开始收集连续非空片段并递增 ptr
        while (ptr < data.length && data[ptr] != null) {
            ans.add(data[ptr++]);
        }
        return ans;
    }
}

/**
 * Your OrderedStream object will be instantiated and called as such:
 * OrderedStream obj = new OrderedStream(n);
 * List<String> param_1 = obj.insert(idKey,value);
 */
