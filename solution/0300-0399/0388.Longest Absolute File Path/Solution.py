# ============================================================================
# 388. 文件的最长绝对路径 - 方法一：栈模拟目录层级
#
# 【算法思路】
# 输入字符串按 '\n' 分行，每行开头的 '\t' 数量 ident 代表当前目录或文件的深度（0 表示根目录层）。
# 用栈 stk 顺序维护从根目录到当前父目录各层的绝对路径长度：
# 1）统计当前行的制表符个数 ident，随后扫描至换行或串尾，统计本节点名称长度 cur，若包含 '.' 则标记为文件 isFile；
# 2）将栈顶回退到深度 ident：当 stk.size() > ident 时不断弹栈（相当于返回上级目录）；
# 3）若此时栈非空，说明存在父目录，当前路径总长度为 父目录路径长度 + 1 (斜杠 '/') + cur；
# 4）若是目录（!isFile），将 cur 压栈供子项使用；若是文件，则用 cur 更新最长文件绝对路径长度 ans。
#
# 【图示推演】
# 示例 input = 「dir\n\tsubdir1\n\t\tfile1.ext\n\tsubdir2\n\t\tfile2.ext」：
#   「dir」       (ident=0, 目录, len=3)  -> stk=[3]
#   「\tsubdir1」 (ident=1, 目录, len=7)  -> cur=3+1+7=11 -> stk=[3, 11]
#   「\t\tfile1.ext」(ident=2, 文件, len=9)-> cur=11+1+9=21 -> ans=21
#   「\tsubdir2」 (ident=1, 目录, len=7)  -> 弹出至 size==1 (stk=[3]) -> cur=3+1+7=11 -> stk=[3, 11]
#   「\t\tfile2.ext」(ident=2, 文件, len=9)-> cur=11+1+9=21 -> ans=21。
#
# 【复杂度分析】
# 时间复杂度：O(n)，字符串每个字符仅扫描一次，栈操作总计 O(n)；空间复杂度：O(n)，栈深度不超过最大目录深度。
# ============================================================================

class Solution:
    def lengthLongestPath(self, input: str) -> int:
        i, n = 0, len(input)
        ans = 0
        stk = []
        while i < n:
            ident = 0
            # 统计每行开头的 '\t' 数量，获取嵌套深度 ident
            while input[i] == '\t':
                ident += 1
                i += 1

            cur, isFile = 0, False
            # 统计条目名长度 cur 并通过 '.' 判断是否为文件
            while i < n and input[i] != '\n':
                cur += 1
                if input[i] == '.':
                    isFile = True
                i += 1
            i += 1

            # popd
            # 栈深大于当前缩进时弹栈，相当于退出子目录返回上级
            while len(stk) > 0 and len(stk) > ident:
                stk.pop()

            # 若有父目录，累加父路径长度和分隔符 '/' 的长度 1
            if len(stk) > 0:
                cur += stk[-1] + 1

            # pushd
            # 目录压栈以供后续文件拼接；文件则更新最大长度 ans
            if not isFile:
                stk.append(cur)
                continue

            ans = max(ans, cur)

        return ans
