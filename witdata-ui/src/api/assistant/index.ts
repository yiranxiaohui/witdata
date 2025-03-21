export const getApiUrl = (endpoint: string): string => {
    const baseUrl = "http://localhost:12800";
    return `${baseUrl}/oneapi${endpoint}`;
};

export const streamUrl = getApiUrl('/chat/stream');