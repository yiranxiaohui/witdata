
export const requireImg = (imgPath: string) => {
    return new URL(`${imgPath}`, import.meta.url).href
}