<template>
    <div class="article-container">
        <div class="article">
            <p class="text">文章推荐</p>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.article-container {
    display: flex;
    width: 100%;
    justify-content: center;
    .article {
        width: 88%;
        background-color: white;
        border-radius: 15px;
        padding: 3%;
        padding-top: 0%;
        .text {
            font-size: 16px;
            font-weight: bolder;
        }
        .image {
            display: flex;
            .name {
                margin: 3%;
                font-size: 15px;
            }
        }
    }
}
</style>