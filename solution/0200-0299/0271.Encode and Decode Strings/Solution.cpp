// clang-format off
// ============================================================================
// 271. 字符串的编码与解码 - 方法一：定长长度前缀编码
//
// 【题目描述】
// 请你设计一个算法，可以将一个 字符串列表 编码成为一个 字符串。这个编码后的字符串是可以通过网络进行高效传送的，并且可以在接收端被解码回原来的字符串列表。
//
// 1 号机（发送方）有如下函数：
//
// string encode(vector<string> strs) {
//  // ... your code
// return encoded_string;
// }
//
// 2 号机（接收方）有如下函数：
//
// vector<string> decode(string s) {
//  //... your code
// return strs;
// }
//
// 1 号机（发送方）执行：
//
// string encoded_string = encode(strs);
//
// 2 号机（接收方）执行：
//
// vector<string> strs2 = decode(encoded_string);
//
// 此时，2 号机（接收方）的 strs2 需要和 1 号机（发送方）的 strs 相同。
//
// 请你来实现这个 encode 和 decode 方法。
//
// 不允许使用任何序列化方法解决这个问题（例如 eval）。
//
// 示例 1：
//
// 输入：dummy_input = ["Hello","World"]
// 输出：["Hello","World"]
// 解释：
// 1 号机：
// Codec encoder = new Codec();
// String msg = encoder.encode(strs);
// Machine 1 ---msg---> Machine 2
//
// 2 号机：
// Codec decoder = new Codec();
// String[] strs = decoder.decode(msg);
//
// 示例 2：
//
// 输入：dummy_input = [""]
// 输出：[""]
//
// 提示：
//
// - 1 <= strs.length <= 200
//
// - 0 <= strs[i].length <= 200
//
// - strs[i] 包含 256 个有效 ASCII 字符中的任何可能字符。
//
// 进阶：你能编写一个通用算法来处理任何可能的字符集吗？
//
// 【算法思路】
// 字符串中可能包含任意字符（甚至空串或特殊符号），因此不能简单使用特殊分隔符切分。
// 采用「长度前缀 + 原文」的帧格式进行序列化：编码时，将每个字符串的长度以固定长度的头部（如 4 位十进制字符串、4 字节二进制整数或 16 位字符）写入结果，紧接着拼接字符串本体。
// 解码时，循环读取固定长度的头部解析出当前字符串长度 size，再精确向后截取 size 个字符作为还原字符串并移动游标，直至到达末尾。
//
// 【图示推演】
// 以 strs = [「Hello」, 「World」] 为例（采用 4 位长度前缀格式）：
//   编码：
//     「Hello」(长度 5) -> 「0005Hello」
//     「World」(长度 5) -> 「0005World」
//     拼接输出：「0005Hello0005World」
//   解码：
//     i=0 读 4 位「0005」-> size=5 -> 截取 [4..9)=「Hello」, i=9
//     i=9 读 4 位「0005」-> size=5 -> 截取 [13..18)=「World」, i=18 结束
//
// 【复杂度分析】
// 时间复杂度：O(L)，编码与解码均线性扫描所有字符一次，其中 L 为所有字符串总长度。
// 空间复杂度：O(L)，用于构造编码串或解码列表。
//
// 【语言实现说明】
// C++ 实现直接将 4 字节整型 size 的内存字节作为二进制长度头部拼接，解码时用 memcpy 读出。
// ============================================================================
// clang-format on

class Codec {
public:
    // Encodes a list of strings to a single string.
    string encode(vector<string>& strs) {
        string ans;
        for (string s : strs) {
            int size = s.size();
            // 将整型长度的原始字节作为定长头部写入编码串
            ans += string((const char*) &size, sizeof(size));
            ans += s;
        }
        return ans;
    }

    // Decodes a single string to a list of strings.
    vector<string> decode(string s) {
        vector<string> ans;
        int i = 0, n = s.size();
        int size = 0;
        while (i < n) {
            // 从头部二进制字节恢复字符串长度 size
            memcpy(&size, s.data() + i, sizeof(size));
            i += sizeof(size);
            // 按精确长度截取原字符串并推进读取指针
            ans.push_back(s.substr(i, size));
            i += size;
        }
        return ans;
    }
};

// Your Codec object will be instantiated and called as such:
// Codec codec;
// codec.decode(codec.encode(strs));