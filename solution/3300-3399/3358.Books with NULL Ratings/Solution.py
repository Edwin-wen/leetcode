# ============================================================================
# 3358. 评分为 NULL 的图书 - 方法一：条件筛选与排序
# 【算法思路】
# 直接在 books 表中筛选出评分 rating 为 NULL（缺失）的图书记录。
# 投影保留题目要求的 book_id、title、author、published_year 四个字段，并按 book_id 升序排序输出。
# 【图示推演】
# books 表：id=1(rating=4.5), id=2(rating=NULL), id=3(rating=NULL)
# 条件过滤 WHERE rating IS NULL -> 保留 id=2, 3
# 选取四列并按 book_id 升序输出
# 【复杂度分析】
# 时间复杂度：O(n log n)，扫描筛选 O(n)，按 book_id 排序 O(n log n)。
# 空间复杂度：O(n)，存储筛选结果集。
# ============================================================================

import pandas as pd


def find_unrated_books(books: pd.DataFrame) -> pd.DataFrame:
    # 筛选出 rating 为缺失值（NULL）的图书
    unrated_books = books[books["rating"].isnull()]
    # 选取指定四列并按 book_id 升序排序
    return unrated_books[["book_id", "title", "author", "published_year"]].sort_values(
        by="book_id"
    )
