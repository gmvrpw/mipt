import torch
import timm


class VitModule(torch.nn.Module):
    def __init__(self, num_classes=10):
        super(VitModule, self).__init__()

        self.backbone = timm.create_model(
            'vit_tiny_patch16_224', pretrained=True)
        self.backbone.head = torch.nn.Identity()
        for param in self.backbone.parameters():
            param.requires_grad = False

        self.head = torch.nn.Linear(self.backbone.embed_dim, num_classes)

    def forward(self, x):
        x = self.backbone(x)
        x = self.head(x)
        return x
