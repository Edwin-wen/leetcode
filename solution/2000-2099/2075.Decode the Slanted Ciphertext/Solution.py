# ============================================================================
# 2075. 解码斜向换位密码 - 方法一：模拟
# 【算法思路】
# 密文 encodedText 是按行拼接矩阵得到的，已知行数 rows，则矩阵列数 cols = len(encodedText) / rows。
# 矩阵坐标 (x, y) 对应一维字符串下标 x * cols + y。按加密顺序从第一行每一列 j = 0..cols-1 出发，
# 沿右下方对角线 (x+1, y+1) 依次读取字符拼接，最后去掉原文不含有的尾随空格即可。
# 【图示推演】
# 示例: encodedText = 「ch   ie   pr」, rows = 3, cols = 4
# 矩阵按行排列: 第0行「ch  」, 第1行「 ie 」, 第2行「  pr」
# j=0 对角线: (0,0)='c', (1,1)='i', (2,2)='p' -> 「cip」
# j=1 对角线: (0,1)='h', (1,2)='e', (2,3)='r' -> 「her」
# j=2,3 读出空格，去除尾随空格后返回 「cipher」
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为 encodedText 的长度，每个有效位置至多访问一次。
# 空间复杂度：O(n)，用于构造解码后的结果字符串。
# ============================================================================

class Solution:
    def decodeCiphertext(self, encodedText: str, rows: int) -> str:
        ans = []
        # 计算矩阵列数 cols，并通过 x * cols + y 定位二维字符
        cols = len(encodedText) // rows
        for j in range(cols):
            x, y = 0, j
            # 沿右下方对角线依次收集字符，最后 rstrip 去除尾随空格
            while x < rows and y < cols:
                ans.append(encodedText[x * cols + y])
                x, y = x + 1, y + 1
        return ''.join(ans).rstrip()
