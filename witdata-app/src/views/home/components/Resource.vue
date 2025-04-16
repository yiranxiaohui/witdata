<template>
    <div class="resource-container">
        <div class="resource">
            <p class="text">资源推荐</p>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.resource-container {
    display: flex;
    width: 100%;
    justify-content: center;
    .resource {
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