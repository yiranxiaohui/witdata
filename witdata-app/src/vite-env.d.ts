/// <reference types="vite/client" />

declare module "*.vue" {
  import type { DefineComponent } from "vue";
  const component: DefineComponent<{}, {}, any>;
  export default component;
}

declare module 'markdown-it' {
  interface MarkdownItOptions {
    html?: boolean;
    xhtmlOut?: boolean;
    breaks?: boolean;
    langPrefix?: string;
    linkify?: boolean;
    typographer?: boolean;
    quotes?: string | string[];
    highlight?: (str: string, lang: string) => string;
    [key: string]: any;
  }

  interface MarkdownIt {
    render(md: string): string;
  }
  
  const MarkdownIt: {
    new (options?: MarkdownItOptions): MarkdownIt;
    new (preset: string, options?: MarkdownItOptions): MarkdownIt;
  };
  
  export default MarkdownIt;
}

