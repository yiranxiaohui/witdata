export type Environment = {
    id: string,
    name: string,
    type: string,
    prefixCommand: string,
    suffixCommand: string,
    imageName: string,
    containerEnv: Array<string>
}