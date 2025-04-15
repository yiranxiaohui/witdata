export declare function install(path: string): Promise<void>;
export declare function download(url: string, path: string, callback: (arg0: {
    progressTotal: number;
    total: number;
}) => void): Promise<{
    url: string;
    path: string;
}>;
